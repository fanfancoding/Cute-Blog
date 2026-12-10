package uno.tarzan.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uno.tarzan.api.mapper.PingMapper;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class PingController {

	private final PingMapper pingMapper;

	public PingController(PingMapper pingMapper) {
		this.pingMapper = pingMapper;
	}

	// 不碰数据库，只验证接口本身能通：GET /api/ping
	@GetMapping("/ping")
	public Map<String, String> ping() {
		return Map.of("message", "pong");
	}

	// 真正走一次数据库连接：GET /api/db
	@GetMapping("/db")
	public Map<String, Object> db() {
		return Map.of("database", pingMapper.currentDatabase(), "mysqlVersion", pingMapper.mysqlVersion());
	}

}
