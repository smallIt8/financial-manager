package org.example.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Profile("application")
public class BrowserLauncherRunner implements ApplicationRunner {

	@Value("${server.port}")
	private int serverPort;

	@Value("${server.servlet.context-path}")
	private String contextPath;

	@Override
	public void run(ApplicationArguments args) {
		String url = "http:localhost:" + serverPort + contextPath;
		try {
			Runtime.getRuntime().exec("cmd /c start chrome " + url);
		} catch (IOException e) {
			System.err.println("Не удалось открыть браузер через cmd: " + e.getMessage());
		}
	}
}
