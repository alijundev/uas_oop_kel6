INSERT INTO members (name, username, role) VALUES
('Project Manager', 'pm', 'PROJECT_MANAGER'),
('Sulfikar', 'sulfikar', 'MEMBER'),
('Jesita', 'jesita', 'MEMBER'),
('Ikram', 'ikram', 'MEMBER'),
('Zahran', 'zahran', 'MEMBER');

INSERT INTO projects (name, description) VALUES
('Website UMKM Desa', 'Aplikasi website untuk profil dan katalog produk UMKM desa.');

INSERT INTO project_members (project_id, member_id, project_role) VALUES
(1, 1, 'Project Manager'),
(1, 2, 'Backend Developer'),
(1, 3, 'Frontend Developer'),
(1, 4, 'Tester'),
(1, 5, 'Integrator');

INSERT INTO tasks (project_id, assigned_member_id, title, description, deadline, status) VALUES
(1, 2, 'Membuat database aplikasi', 'Membuat schema database dan seed data awal.', '2026-06-25', 'TODO'),
(1, 3, 'Membuat tampilan dashboard', 'Membuat tampilan dashboard CLI/menu utama aplikasi.', '2026-06-26', 'TODO'),
(1, 4, 'Melakukan testing aplikasi', 'Menguji fitur login, task, progress, dan report.', '2026-06-27', 'TODO'),
(1, 5, 'Integrasi fitur laporan', 'Mengintegrasikan report progress project.', '2026-06-28', 'TODO');