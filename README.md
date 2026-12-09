# volunteer — клієнт бази даних «Волонтерський центр» (Java + Hibernate + PostgreSQL)

Практична робота №3 
Студент: Самойлов Олег Олегович, група КІ-25.

## Схема бази даних (3НФ)

| Таблиця | PK | FK | Атрибути |
|---|---|---|---|
| `projects` | `project_id` | — | `name` (UNIQUE), `coordinator`, `email` |
| `shifts` | `shift_number` | `project_id → projects` | `shift_date` |
| `volunteers` | `volunteer_id` | — | `full_name` (UNIQUE), `join_year` |
| `skills` | `skill_id` | — | `name` (UNIQUE) |
| `volunteer_skills` | (`volunteer_id`, `skill_id`) | → `volunteers`, → `skills` | — |
| `shift_participations` | (`shift_number`, `volunteer_id`) | → `shifts`, → `volunteers` | `hours_worked` |

## Кроки виконання
1. Встановлено локально PostgreSQL, Maven та Java 21.
1. Створив базу даних `volunteer`.
1. Зібрав програму: `mvn clean install`.
1. Запустив програму: `mvn exec:java -D"exec.mainClass=com.volunteer.MainApp"`.


## Результати виконання програми
Програма виводить 21 рядок початкової таблиці в 1НФ (12 записів участі × кількість навичок волонтера).

```
[INFO] Scanning for projects...
[INFO] 
[INFO] ----------------------< com.volunteer:volunteer >-----------------------
[INFO] Building volunteer-center 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- exec:3.8.0:java (default-cli) @ volunteer ---
mvn :     . 09, 2026 11:17:33    org.hibernate.Version logVersion
At line:1 char:1
+ mvn exec:java -D"exec.mainClass=com.volunteer.MainApp" 2>&1 | Out-Fil ...
+ ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    + CategoryInfo          : NotSpecified: (    . 09, 2026 ...sion logVersion:String) [], RemoteException
    + FullyQualifiedErrorId : NativeCommandError
 
INFO: HHH000412: Hibernate ORM core version 5.6.14.Final
    . 09, 2026 11:17:33    org.hibernate.annotations.common.reflection.java.JavaReflectionManager <clinit>
INFO: HCANN000001: Hibernate Commons Annotations {5.1.2.Final}
    . 09, 2026 11:17:33    org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl configure
WARN: HHH10001002: Using Hibernate built-in connection pool (not for production use!)
    . 09, 2026 11:17:33    org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCrea
tor
INFO: HHH10001005: using driver [org.postgresql.Driver] at URL [jdbc:postgresql://localhost:5432/volunteer]
    . 09, 2026 11:17:33    org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCrea
tor
INFO: HHH10001001: Connection properties: {password=****, user=postgres}
    . 09, 2026 11:17:33    org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl buildCrea
tor
INFO: HHH10001003: Autocommit mode: false
    . 09, 2026 11:17:33    org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PooledCon
nections <init>
INFO: HHH000115: Hibernate connection pool size: 20 (min=1)
    . 09, 2026 11:17:34    org.hibernate.dialect.Dialect <init>
INFO: HHH000400: Using dialect: org.hibernate.dialect.PostgreSQLDialect
Hibernate: 
    
    alter table shift_participations 
       drop constraint FKe1b5m8l4e7tc2xax8qodn1e9l
    . 09, 2026 11:17:34    org.hibernate.resource.transaction.backend.jdbc.internal.DdlTransactionIsolatorNonJtaImpl ge
tIsolatedConnection
INFO: HHH10001501: Connection obtained from JdbcConnectionAccess [org.hibernate.engine.jdbc.env.internal.JdbcEnvironmen
tInitiator$ConnectionProviderJdbcConnectionAccess@176a417b] for (non-JTA) DDL execution was not in auto-commit mode; th
e Connection 'local transaction' will be committed and the Connection will be set into auto-commit mode.
Hibernate: 
    
    alter table shift_participations 
       drop constraint FKt4vvoq3ubustud7w4cj3y7hul
Hibernate: 
    
    alter table shifts 
       drop constraint FKtob08qh9txost2vw8c3xfs6u3
Hibernate: 
    
    alter table volunteer_skills 
       drop constraint FKt3r5slh3albsp8xoqxhp7ehd5
Hibernate: 
    
    alter table volunteer_skills 
       drop constraint FKnxb6p0d64p91vxsvkj9uclfm7
Hibernate: 
    
    drop table if exists projects cascade
Hibernate: 
    
    drop table if exists shift_participations cascade
Hibernate: 
    
    drop table if exists shifts cascade
Hibernate: 
    
    drop table if exists skills cascade
Hibernate: 
    
    drop table if exists volunteer_skills cascade
Hibernate: 
    
    drop table if exists volunteers cascade
Hibernate: 
    
    create table projects (
       project_id  serial not null,
        coordinator varchar(255) not null,
        email varchar(255) not null,
        name varchar(255) not null,
        primary key (project_id)
    )
    . 09, 2026 11:17:34    org.hibernate.resource.transaction.backend.jdbc.internal.DdlTransactionIsolatorNonJtaImpl ge
tIsolatedConnection
INFO: HHH10001501: Connection obtained from JdbcConnectionAccess [org.hibernate.engine.jdbc.env.internal.JdbcEnvironmen
tInitiator$ConnectionProviderJdbcConnectionAccess@858e5fb] for (non-JTA) DDL execution was not in auto-commit mode; the
 Connection 'local transaction' will be committed and the Connection will be set into auto-commit mode.
Hibernate: 
    
    create table shift_participations (
       shift_number int4 not null,
        volunteer_id int4 not null,
        hours_worked int4 not null,
        primary key (shift_number, volunteer_id)
    )
Hibernate: 
    
    create table shifts (
       shift_number int4 not null,
        shift_date date not null,
        project_id int4 not null,
        primary key (shift_number)
    )
Hibernate: 
    
    create table skills (
       skill_id  serial not null,
        name varchar(255) not null,
        primary key (skill_id)
    )
Hibernate: 
    
    create table volunteer_skills (
       skill_id int4 not null,
        volunteer_id int4 not null,
        primary key (skill_id, volunteer_id)
    )
Hibernate: 
    
    create table volunteers (
       volunteer_id  serial not null,
        full_name varchar(255) not null,
        join_year int4 not null,
        primary key (volunteer_id)
    )
Hibernate: 
    
    alter table projects 
       add constraint UK_1e447b96pedrvtxw44ot4qxem unique (name)
Hibernate: 
    
    alter table skills 
       add constraint UK_85woe63nu9klkk9fa73vf0jd0 unique (name)
Hibernate: 
    
    alter table volunteers 
       add constraint UK_agoykd10jllbyjc3kokyccd36 unique (full_name)
Hibernate: 
    
    alter table shift_participations 
       add constraint FKe1b5m8l4e7tc2xax8qodn1e9l 
       foreign key (shift_number) 
       references shifts
Hibernate: 
    
    alter table shift_participations 
       add constraint FKt4vvoq3ubustud7w4cj3y7hul 
       foreign key (volunteer_id) 
       references volunteers
Hibernate: 
    
    alter table shifts 
       add constraint FKtob08qh9txost2vw8c3xfs6u3 
       foreign key (project_id) 
       references projects
Hibernate: 
    
    alter table volunteer_skills 
       add constraint FKt3r5slh3albsp8xoqxhp7ehd5 
       foreign key (skill_id) 
       references skills
Hibernate: 
    
    alter table volunteer_skills 
       add constraint FKnxb6p0d64p91vxsvkj9uclfm7 
       foreign key (volunteer_id) 
       references volunteers
Hibernate: 
    insert 
    into
        projects
        (coordinator, email, name) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        projects
        (coordinator, email, name) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        skills
        (name) 
    values
        (?)
Hibernate: 
    insert 
    into
        skills
        (name) 
    values
        (?)
Hibernate: 
    insert 
    into
        skills
        (name) 
    values
        (?)
Hibernate: 
    insert 
    into
        skills
        (name) 
    values
        (?)
Hibernate: 
    insert 
    into
        skills
        (name) 
    values
        (?)
Hibernate: 
    insert 
    into
        volunteers
        (full_name, join_year) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        volunteers
        (full_name, join_year) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        volunteers
        (full_name, join_year) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        volunteers
        (full_name, join_year) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        volunteer_skills
        (skill_id, volunteer_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        volunteer_skills
        (skill_id, volunteer_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        volunteer_skills
        (skill_id, volunteer_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        volunteer_skills
        (skill_id, volunteer_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        volunteer_skills
        (skill_id, volunteer_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        volunteer_skills
        (skill_id, volunteer_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        volunteer_skills
        (skill_id, volunteer_id) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        shifts
        (project_id, shift_date, shift_number) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shifts
        (project_id, shift_date, shift_number) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shifts
        (project_id, shift_date, shift_number) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shifts
        (project_id, shift_date, shift_number) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shifts
        (project_id, shift_date, shift_number) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shift_participations
        (hours_worked, shift_number, volunteer_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shift_participations
        (hours_worked, shift_number, volunteer_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shift_participations
        (hours_worked, shift_number, volunteer_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shift_participations
        (hours_worked, shift_number, volunteer_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shift_participations
        (hours_worked, shift_number, volunteer_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shift_participations
        (hours_worked, shift_number, volunteer_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shift_participations
        (hours_worked, shift_number, volunteer_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shift_participations
        (hours_worked, shift_number, volunteer_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shift_participations
        (hours_worked, shift_number, volunteer_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shift_participations
        (hours_worked, shift_number, volunteer_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shift_participations
        (hours_worked, shift_number, volunteer_id) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        shift_participations
        (hours_worked, shift_number, volunteer_id) 
    values
        (?, ?, ?)
Дані успішно збережено!
Hibernate: 
    select
        shift1_.shift_number as col_0_0_,
        shift1_.shift_date as col_1_0_,
        project2_.name as col_2_0_,
        project2_.coordinator as col_3_0_,
        project2_.email as col_4_0_,
        volunteer3_.full_name as col_5_0_,
        volunteer3_.join_year as col_6_0_,
        shiftparti0_.hours_worked as col_7_0_,
        skill5_.name as col_8_0_ 
    from
        shift_participations shiftparti0_ 
    inner join
        shifts shift1_ 
            on shiftparti0_.shift_number=shift1_.shift_number 
    inner join
        projects project2_ 
            on shift1_.project_id=project2_.project_id 
    inner join
        volunteers volunteer3_ 
            on shiftparti0_.volunteer_id=volunteer3_.volunteer_id 
    inner join
        volunteer_skills volunteers4_ 
            on volunteer3_.volunteer_id=volunteers4_.volunteer_id 
    inner join
        skills skill5_ 
            on volunteers4_.skill_id=skill5_.skill_id 
    order by
        shift1_.shift_number,
        volunteer3_.full_name,
        skill5_.name
Початкова таблиця "Волонтерський центр" у 1НФ (рядків: 21):
==================================================
Номер зміни: 2001
Дата зміни: 2026-09-02
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Оксана Сидоренко
Рік приєднання: 2022
Відпрацьовано годин: 3
Навичка волонтера: Водіння
--------------------------------------------------
Номер зміни: 2001
Дата зміни: 2026-09-02
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Оксана Сидоренко
Рік приєднання: 2022
Відпрацьовано годин: 3
Навичка волонтера: Організація подій
--------------------------------------------------
Номер зміни: 2001
Дата зміни: 2026-09-02
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Петро Коваль
Рік приєднання: 2024
Відпрацьовано годин: 2
Навичка волонтера: Водіння
--------------------------------------------------
Номер зміни: 2001
Дата зміни: 2026-09-02
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Петро Коваль
Рік приєднання: 2024
Відпрацьовано годин: 2
Навичка волонтера: Дрібний ремонт
--------------------------------------------------
Номер зміни: 2001
Дата зміни: 2026-09-02
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Юрій Мельник
Рік приєднання: 2024
Відпрацьовано годин: 4
Навичка волонтера: Робота з текстами
--------------------------------------------------
Номер зміни: 2002
Дата зміни: 2026-09-03
Проєкт: Чистий берег
Координатор: Іван Мороз
Пошта проєкту: river@example.org
Волонтер: Леся Романюк
Рік приєднання: 2023
Відпрацьовано годин: 5
Навичка волонтера: Організація подій
--------------------------------------------------
Номер зміни: 2002
Дата зміни: 2026-09-03
Проєкт: Чистий берег
Координатор: Іван Мороз
Пошта проєкту: river@example.org
Волонтер: Леся Романюк
Рік приєднання: 2023
Відпрацьовано годин: 5
Навичка волонтера: Фотозвіт
--------------------------------------------------
Номер зміни: 2002
Дата зміни: 2026-09-03
Проєкт: Чистий берег
Координатор: Іван Мороз
Пошта проєкту: river@example.org
Волонтер: Юрій Мельник
Рік приєднання: 2024
Відпрацьовано годин: 2
Навичка волонтера: Робота з текстами
--------------------------------------------------
Номер зміни: 2003
Дата зміни: 2026-09-05
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Оксана Сидоренко
Рік приєднання: 2022
Відпрацьовано годин: 4
Навичка волонтера: Водіння
--------------------------------------------------
Номер зміни: 2003
Дата зміни: 2026-09-05
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Оксана Сидоренко
Рік приєднання: 2022
Відпрацьовано годин: 4
Навичка волонтера: Організація подій
--------------------------------------------------
Номер зміни: 2003
Дата зміни: 2026-09-05
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Петро Коваль
Рік приєднання: 2024
Відпрацьовано годин: 3
Навичка волонтера: Водіння
--------------------------------------------------
Номер зміни: 2003
Дата зміни: 2026-09-05
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Петро Коваль
Рік приєднання: 2024
Відпрацьовано годин: 3
Навичка волонтера: Дрібний ремонт
--------------------------------------------------
Номер зміни: 2003
Дата зміни: 2026-09-05
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Юрій Мельник
Рік приєднання: 2024
Відпрацьовано годин: 5
Навичка волонтера: Робота з текстами
--------------------------------------------------
Номер зміни: 2004
Дата зміни: 2026-09-07
Проєкт: Чистий берег
Координатор: Іван Мороз
Пошта проєкту: river@example.org
Волонтер: Леся Романюк
Рік приєднання: 2023
Відпрацьовано годин: 5
Навичка волонтера: Організація подій
--------------------------------------------------
Номер зміни: 2004
Дата зміни: 2026-09-07
Проєкт: Чистий берег
Координатор: Іван Мороз
Пошта проєкту: river@example.org
Волонтер: Леся Романюк
Рік приєднання: 2023
Відпрацьовано годин: 5
Навичка волонтера: Фотозвіт
--------------------------------------------------
Номер зміни: 2004
Дата зміни: 2026-09-07
Проєкт: Чистий берег
Координатор: Іван Мороз
Пошта проєкту: river@example.org
Волонтер: Петро Коваль
Рік приєднання: 2024
Відпрацьовано годин: 2
Навичка волонтера: Водіння
--------------------------------------------------
Номер зміни: 2004
Дата зміни: 2026-09-07
Проєкт: Чистий берег
Координатор: Іван Мороз
Пошта проєкту: river@example.org
Волонтер: Петро Коваль
Рік приєднання: 2024
Відпрацьовано годин: 2
Навичка волонтера: Дрібний ремонт
--------------------------------------------------
Номер зміни: 2005
Дата зміни: 2026-09-09
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Леся Романюк
Рік приєднання: 2023
Відпрацьовано годин: 4
Навичка волонтера: Організація подій
--------------------------------------------------
Номер зміни: 2005
Дата зміни: 2026-09-09
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Леся Романюк
Рік приєднання: 2023
Відпрацьовано годин: 4
Навичка волонтера: Фотозвіт
--------------------------------------------------
Номер зміни: 2005
Дата зміни: 2026-09-09
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Оксана Сидоренко
Рік приєднання: 2022
Відпрацьовано годин: 3
Навичка волонтера: Водіння
--------------------------------------------------
Номер зміни: 2005
Дата зміни: 2026-09-09
Проєкт: Допомога літнім
Координатор: Ганна Ткач
Пошта проєкту: help@example.org
Волонтер: Оксана Сидоренко
Рік приєднання: 2022
Відпрацьовано годин: 3
Навичка волонтера: Організація подій
--------------------------------------------------
    . 09, 2026 11:17:34    org.hibernate.engine.jdbc.connections.internal.DriverManagerConnectionProviderImpl$PoolState
 stop
INFO: HHH10001008: Cleaning up connection pool [jdbc:postgresql://localhost:5432/volunteer]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  2.129 s
[INFO] Finished at: 2026-12-09T23:17:34+02:00
[INFO] ------------------------------------------------------------------------

```
