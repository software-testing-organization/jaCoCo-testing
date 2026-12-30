INSERT INTO app_user (id, name, username, password, role, active, provider) VALUES
                                                                                (1000, 'Test User',  'testuser',  'User123!',  'ROLE_USER',  TRUE, 'local'),
                                                                                (1001, 'Other User', 'otheruser', 'Other123!', 'ROLE_USER',  TRUE, 'local'),
                                                                                (1002, 'Test Admin', 'testadmin', 'Admin123!', 'ROLE_ADMIN', TRUE, 'local')
    ON CONFLICT (id) DO NOTHING;

INSERT INTO todo (id, task, author_id) VALUES
                                           (2000, 'Finish lab pack',  1000),
                                           (2001, 'Review test cases', 1001)
    ON CONFLICT (id) DO NOTHING;