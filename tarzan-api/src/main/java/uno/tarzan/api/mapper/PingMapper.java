package uno.tarzan.api.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface PingMapper {

	@Select("SELECT DATABASE()")
	String currentDatabase();

	@Select("SELECT VERSION()")
	String mysqlVersion();

}
