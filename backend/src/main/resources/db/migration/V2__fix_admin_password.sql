-- Set default admin password to "admin123" (BCrypt cost 10)
UPDATE users
SET password_hash = '$2a$10$kNaCmuI5L3a1y23/o76y.OfJWlSvfY23dSe1/jnhHuZKlulETCfG6'
WHERE username = 'admin';
