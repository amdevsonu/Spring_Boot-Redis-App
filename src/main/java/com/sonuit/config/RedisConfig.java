package com.sonuit.config;

import org.apache.catalina.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;

@Configuration
public class RedisConfig {
	@Bean
	JedisConnectionFactory jedisConnectionFactory() {
		JedisConnectionFactory jfc = new JedisConnectionFactory();
		//jfc.setHostName(null);
		//jfc.setPassword(null);
		//jfc.setPort():
		return jfc;
	}
	
//	@Bean
//	RedisTemplate<String, User> redisTemplate(){
//		RedisTemplate<String, User> redisTemplate = new RedisTemplate<>();
//		redisTemplate.setConnectionFactory(jedisConnectionFactory());  //tell to redisTemplate where is Redis Server for that setting ConnectionFactory
//		return redisTemplate;
//	}
	@Bean
	public RedisTemplate<String, Object> redisTemplate(JedisConnectionFactory connectionFactory) {

	    RedisTemplate<String, Object> template = new RedisTemplate<>();
	    template.setConnectionFactory(connectionFactory);  //tell to redisTemplate where is Redis Server for that setting ConnectionFactory

	    return template;
	}
}
