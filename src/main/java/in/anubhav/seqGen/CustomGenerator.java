package in.anubhav.seqGen;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

public class CustomGenerator implements IdentifierGenerator {

	@Override
	public Object generate(SharedSessionContractImplementor session, Object object) {
		String prefix = "imocha";
		String suffix = "";
		//String sql = "select person_id_seq.nextval from dual";
		String sql="SELECT nextval('person_id_seq')"; //postgres syntax

		try {
			//Connection con = session.connection(); -> changes to below line
			Connection con = session.getJdbcConnectionAccess().obtainConnection();
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			if (rs.next()) {
				int seqval = rs.getInt(1);
				suffix=String.valueOf(seqval);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return prefix + suffix;
	}
}
