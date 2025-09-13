INSERT INTO users (id, username, full_name, designation, email, password, enabled) VALUES
(1,'alice','Alice Smith','Developer','alice@example.com','password',true),
(2,'bob','Bob Singh','Team Lead','bob@example.com','password',true),
(3,'carol','Carol Jones','Manager','carol@example.com','password',true);

INSERT INTO delegation_rule (id, from_designation, to_designation, condition_json, active) VALUES
(1,'Developer','Team Lead',NULL,true),
(2,'Team Lead','Manager',NULL,true);
