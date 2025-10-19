--Import data in table
COPY public.person (person_id, user_name, password, first_name, last_name, email, create_date) FROM stdin;
fde5b577-4849-4e9a-8606-2bb125e0c310	alexander	$2a$10$n0Sy0oQpiZIvrXoiA/ihGuLcDCMcieyl//J5Ewr9BK0gJfhpFIhKC	ALEXANDER	ALEXANDROV	a_alexandrov@tut.by	2025-07-20 00:00:00
71409194-144c-4041-9e6a-7f29833d4028	denis	$2a$10$WSuaeZKMgz0CAfduGJiqdOpq.O0t/MNoUXrbEqyBo8ngdW/7uuRGG	DENIS	DENISOV	d_denisov@tut.by	2025-07-20 00:00:00
6440886b-173d-43cf-b9b3-3ccb96640af5	ivan	$2a$10$KnWkkS5R3ovdf2K2np7i.OhAtHDGiyjE2xlU6iHknDiGgQSP2vwB2	IVAN	IVANOV	i_ivanov@tut.by	2025-07-20 00:00:00
fe304347-37ab-45b5-b36d-ea762cb47555	qwerty	$2a$10$T/RJPyqMiIZNPDBadZjsZeDnCM28pdAjVA/ArFYDy1U5.JBl7hiUm	QWERTY	QWERTY	qwerty@tut.by	2025-07-20 22:30:29
56a87587-ca86-4b26-9ee1-962c5a822a3f	aleksey	$2a$10$7d/cZGLOt0Xc/rtJ8F2cs.iQXAHvAAI0M.1iQyQaaOnXp5A/zb5gm	ALEKSEY	ALEKSEEV	a_alekseev@tut.by	2025-08-05 01:08:48
a251f7cf-3ba0-4e7c-baa9-d8e8414e782c	admin	$2a$10$WV8UgCK6nXKDGXdHPKLZq.EXiaLro9hrsW8ZuLM4US5Yih9VNnVDu	ILIYA	LUKYANOV	smallit88@gmail.com	2025-07-20 00:00:00
\.
COPY public.category (category_id, category_name, type, person_id) FROM stdin;
98eeb000-7c99-419f-bdb4-5f5aa1cc741a	продукты	EXPENSE	a251f7cf-3ba0-4e7c-baa9-d8e8414e782c
1c9a1550-7378-4195-b323-35884abad97b	Зарплата	INCOME	a251f7cf-3ba0-4e7c-baa9-d8e8414e782c
5f57ca11-6914-4efe-9a2f-a28de3352af7	Допки	INCOME	a251f7cf-3ba0-4e7c-baa9-d8e8414e782c
d21a3094-3d63-4256-983a-da9354b10c7a	развлечения	EXPENSE	a251f7cf-3ba0-4e7c-baa9-d8e8414e782c
15ab85c8-02ca-41ed-afe2-72ffb80bbaa7	фрукты	EXPENSE	a251f7cf-3ba0-4e7c-baa9-d8e8414e782c
\.
COPY public.family (family_id, family_name, person_id) FROM stdin;
294ab7db-9e40-4898-9f93-d9d04f5c45bd	ЛУКЬЯНОВ	a251f7cf-3ba0-4e7c-baa9-d8e8414e782c
\.
COPY public.family_person (family_id, person_id) FROM stdin;
\.
COPY public.financial_goal (financial_goal_id, financial_goal_name, target_amount, end_date, person_id,
                            create_date) FROM stdin;
3ca3caef-e545-407c-a79c-2e126011b3c2	на квартиру	100000.00	2027-02-01	a251f7cf-3ba0-4e7c-baa9-d8e8414e782c	2025-09-10 16:01:25.706721
\.
COPY public.budget (budget_id, budget_name, category_id, budget_limit, period, person_id) FROM stdin;
cf61ca83-06a3-4d09-9fcc-f0e33ef08963	еда	98eeb000-7c99-419f-bdb4-5f5aa1cc741a	350.00	2025-09-30	a251f7cf-3ba0-4e7c-baa9-d8e8414e782c
\.
COPY public.transaction (transaction_id, transaction_name, type, category_id, amount, person_id, transaction_date,
                         create_date) FROM stdin;
55d885cb-0ff3-43d8-ad79-c318f60957ea	помидоры	EXPENSE	98eeb000-7c99-419f-bdb4-5f5aa1cc741a	1.50	a251f7cf-3ba0-4e7c-baa9-d8e8414e782c	2025-09-09	2025-09-09 00:00:00
c9f827a9-39e8-426d-bea5-213a7092c8c6	стошка	INCOME	5f57ca11-6914-4efe-9a2f-a28de3352af7	400.00	a251f7cf-3ba0-4e7c-baa9-d8e8414e782c	2025-08-25	2025-08-30 00:00:00
\.