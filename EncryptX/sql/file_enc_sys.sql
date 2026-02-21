CREATE DATABASE file_enc_sys;
USE file_enc_sys;

CREATE TABLE user_data (
  user_id INT PRIMARY KEY,
  name VARCHAR(255),
  password VARCHAR(255)
);

CREATE TABLE uploads (
  file_id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT,
  data LONGBLOB,
  file_key VARCHAR(255),
  file_name VARCHAR(255),
  description VARCHAR(255),
  FOREIGN KEY (user_id) REFERENCES user_data(user_id)
);
