package org.example.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
@Profile("dev")
public class BrowserLauncherRunner implements ApplicationRunner {

	@Value("${server.port}")
	private int serverPort;
	@Value("${server.address}")
	private String serverAddress;


	@Override
	public void run(ApplicationArguments args) {
		String url = "http:" + serverAddress + ":" + serverPort;
		try {
			log.info("Запуск приложения и отображение главной страницы");
			Runtime.getRuntime().exec("cmd /c start chrome " + url);
		} catch (IOException e) {
			System.err.println("Не удалось открыть браузер через cmd: " + e.getMessage());
		}
	}
}
