INSERT INTO public."type" (id, "name", description) VALUES (4, 'Add Funds', 'Add funds to wallet');
INSERT INTO public."type" (id, "name", description) VALUES (5, 'Withdraw Funds', 'Withdraw funds from wallet');

SELECT setval('type_seq', max(id)) FROM public."type";
