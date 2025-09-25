package com.project.java.config;

import javax.sql.DataSource;
import javax.swing.JOptionPane;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.project.java.common.AppCommon;


@PropertySource("application.properties")
public class ConnectionConfig {

	@Value("${masterdbname}")
	private String masterDb;

	@Value("${trandbname}")
	private String tranDb;

	@Value("${driver}")
	private String driver;

	@Value("${servername}")
	private String serverName;

	@Value("${portno}")
	private int portNo;

	@Value("${name}")
	private String userName;

	@Value("${password}")
	private String password;

	@Value("${url}")
	private String url;

	public DataSource getDataSource(String dbName) {
		
		DriverManagerDataSource driverManagerDataSource = null;
		try {
			driverManagerDataSource = new DriverManagerDataSource();
			driverManagerDataSource.setDriverClassName(driver);
			driverManagerDataSource.setUrl(url + serverName + ":" + portNo + ";databasename=" + dbName);
			driverManagerDataSource.setUsername(userName);
			driverManagerDataSource.setPassword(password);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
		}

		return driverManagerDataSource;

	}

	@Bean(value = "masterCon")
	public JdbcTemplate jdbcTemplateMasterCon() {
		AppCommon.setMasterDb(masterDb);
		return new JdbcTemplate(getDataSource(masterDb));

	}

	@Bean(value = "tranCon")
	public JdbcTemplate jdbcTemplateTranCon() {
		AppCommon.setTranDb(tranDb);
		return new JdbcTemplate(getDataSource(tranDb));

	}

}
