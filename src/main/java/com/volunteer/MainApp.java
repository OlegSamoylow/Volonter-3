package com.volunteer;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

/**
 * Головний клас клієнта бази даних волонтерського центру.
 *
 * <p>Програма за допомогою ORM-фреймворку Hibernate виконує дві транзакції:
 * <ul>
 *   <li>Перша: створення схеми бази даних (hbm2ddl) і додавання даних у таблиці projects, shifts,
 *       volunteers, skills, volunteer_skills та shift_participations.</li>
 *   <li>Друга: HQL-запит, який відновлює рядки початкової таблиці "Волонтерський центр"
 *       у першій нормальній формі та повертає їх як об'єкти {@link ShiftInfoDTO}.</li>
 * </ul>
 * </p>
 *
 * @see Project
 * @see Shift
 * @see Volunteer
 * @see Skill
 * @see VolunteerSkill
 * @see ShiftParticipation
 * @see ShiftInfoDTO
 */
public class MainApp {

    public static void main(String[] args) {
        // Виведення в UTF-8, щоб українські символи коректно відображались у консолі
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        // Створення фабрики сесій Hibernate
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Project.class)
                .addAnnotatedClass(Shift.class)
                .addAnnotatedClass(Volunteer.class)
                .addAnnotatedClass(Skill.class)
                .addAnnotatedClass(VolunteerSkill.class)
                .addAnnotatedClass(ShiftParticipation.class)
                .buildSessionFactory();

        // Перша транзакція: додавання даних
        try (Session session = factory.openSession()) {
            session.beginTransaction();

            // Projects
            Project help = newProject("Допомога літнім", "Ганна Ткач", "help@example.org");
            Project river = newProject("Чистий берег", "Іван Мороз", "river@example.org");
            session.save(help);
            session.save(river);

            // Skills
            Skill driving = newSkill("Водіння");
            Skill events = newSkill("Організація подій");
            Skill texts = newSkill("Робота з текстами");
            Skill photo = newSkill("Фотозвіт");
            Skill repair = newSkill("Дрібний ремонт");
            session.save(driving);
            session.save(events);
            session.save(texts);
            session.save(photo);
            session.save(repair);

            // Volunteers
            Volunteer oksana = newVolunteer("Оксана Сидоренко", 2022);
            Volunteer yurii = newVolunteer("Юрій Мельник", 2024);
            Volunteer lesia = newVolunteer("Леся Романюк", 2023);
            Volunteer petro = newVolunteer("Петро Коваль", 2024);
            session.save(oksana);
            session.save(yurii);
            session.save(lesia);
            session.save(petro);

            // VolunteerSkills (навички є загальними властивостями волонтера)
            session.save(newVolunteerSkill(oksana, driving));
            session.save(newVolunteerSkill(oksana, events));
            session.save(newVolunteerSkill(yurii, texts));
            session.save(newVolunteerSkill(lesia, events));
            session.save(newVolunteerSkill(lesia, photo));
            session.save(newVolunteerSkill(petro, driving));
            session.save(newVolunteerSkill(petro, repair));

            // Shifts
            Shift s2001 = newShift(2001, LocalDate.of(2026, 9, 2), help);
            Shift s2002 = newShift(2002, LocalDate.of(2026, 9, 3), river);
            Shift s2003 = newShift(2003, LocalDate.of(2026, 9, 5), help);
            Shift s2004 = newShift(2004, LocalDate.of(2026, 9, 7), river);
            Shift s2005 = newShift(2005, LocalDate.of(2026, 9, 9), help);
            session.save(s2001);
            session.save(s2002);
            session.save(s2003);
            session.save(s2004);
            session.save(s2005);

            // ShiftParticipations (12 записів участі з початкової таблиці)
            session.save(newParticipation(s2001, oksana, 3));
            session.save(newParticipation(s2001, yurii, 4));
            session.save(newParticipation(s2001, petro, 2));
            session.save(newParticipation(s2002, yurii, 2));
            session.save(newParticipation(s2002, lesia, 5));
            session.save(newParticipation(s2003, oksana, 4));
            session.save(newParticipation(s2003, petro, 3));
            session.save(newParticipation(s2003, yurii, 5));
            session.save(newParticipation(s2004, lesia, 5));
            session.save(newParticipation(s2004, petro, 2));
            session.save(newParticipation(s2005, oksana, 3));
            session.save(newParticipation(s2005, lesia, 4));

            session.getTransaction().commit();
            System.out.println("Дані успішно збережено!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Друга транзакція: вибірка початкової таблиці в 1НФ
        try (Session session = factory.openSession()) {
            session.beginTransaction();

            String hql = "SELECT new com.volunteer.ShiftInfoDTO(" +
                    "sh.shiftNumber, sh.shiftDate, " +
                    "p.name, p.coordinator, p.email, " +
                    "v.fullName, v.joinYear, " +
                    "sp.hoursWorked, sk.name) " +
                    "FROM ShiftParticipation sp " +
                    "JOIN sp.shift sh " +
                    "JOIN sh.project p " +
                    "JOIN sp.volunteer v " +
                    "JOIN v.volunteerSkills vs " +
                    "JOIN vs.skill sk " +
                    "ORDER BY sh.shiftNumber, v.fullName, sk.name";

            List<ShiftInfoDTO> results = session.createQuery(hql, ShiftInfoDTO.class).getResultList();

            System.out.println("Початкова таблиця \"Волонтерський центр\" у 1НФ (рядків: " + results.size() + "):");
            System.out.println("==================================================");
            for (ShiftInfoDTO info : results) {
                System.out.println("Номер зміни: " + info.getShiftNumber());
                System.out.println("Дата зміни: " + info.getShiftDate());
                System.out.println("Проєкт: " + info.getProject());
                System.out.println("Координатор: " + info.getCoordinator());
                System.out.println("Пошта проєкту: " + info.getProjectEmail());
                System.out.println("Волонтер: " + info.getVolunteer());
                System.out.println("Рік приєднання: " + info.getJoinYear());
                System.out.println("Відпрацьовано годин: " + info.getHoursWorked());
                System.out.println("Навичка волонтера: " + info.getSkill());
                System.out.println("--------------------------------------------------");
            }

            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            factory.close();
        }
    }

    // ---------- допоміжні методи створення об'єктів ----------

    private static Project newProject(String name, String coordinator, String email) {
        Project p = new Project();
        p.setName(name);
        p.setCoordinator(coordinator);
        p.setEmail(email);
        return p;
    }

    private static Skill newSkill(String name) {
        Skill s = new Skill();
        s.setName(name);
        return s;
    }

    private static Volunteer newVolunteer(String fullName, int joinYear) {
        Volunteer v = new Volunteer();
        v.setFullName(fullName);
        v.setJoinYear(joinYear);
        return v;
    }

    private static VolunteerSkill newVolunteerSkill(Volunteer volunteer, Skill skill) {
        VolunteerSkill vs = new VolunteerSkill();
        vs.setVolunteer(volunteer);
        vs.setSkill(skill);
        return vs;
    }

    private static Shift newShift(int number, LocalDate date, Project project) {
        Shift s = new Shift();
        s.setShiftNumber(number);
        s.setShiftDate(date);
        s.setProject(project);
        return s;
    }

    private static ShiftParticipation newParticipation(Shift shift, Volunteer volunteer, int hours) {
        ShiftParticipation sp = new ShiftParticipation();
        sp.setShift(shift);
        sp.setVolunteer(volunteer);
        sp.setHoursWorked(hours);
        return sp;
    }
}
