

package org.example.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDAO {

	private static final String SERVIDOR = "localhost";
	private static final String PORTA = "3306";
	private static final String USUARIO = "root";
	private static final String SENHA = "1930FOXabc@";

	// Conectar a um banco específico
	public static Connection conectar(String banco) {

		String url = "jdbc:mysql://" + SERVIDOR + ":" + PORTA + "/" + banco;

		try {
			Connection con = DriverManager.getConnection(
					url,
					USUARIO,
					SENHA
			);

			System.out.println("Conectado ao banco: " + banco);

			return con;

		} catch (SQLException e) {

			System.out.println("Erro ao conectar ao banco: " + banco);
			e.printStackTrace();

			return null;
		}
	}

	//Acessorio
	public static Connection conectarAcessorio() {
		return conectar("acessorios_db");
	}

	//Bicicleta
	public static Connection conectarBicicleta() {
		return conectar("bicicletas_db");
	}

	//Cabelo
	public static Connection conectarCabelo() {
		return conectar("cabelos_db");
	}

	//Calçado
	public static Connection conectarCalcado() {
		return conectar("calcados_db");
	}
	//Capacete
	public static Connection conectarCapacete() {
		return conectar("capacetes-db");
	}
	//Ciclista
	public static Connection conectarCiclista() {
		return conectar("ciclistas_db");
	}
}
