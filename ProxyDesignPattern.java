package com.act21.hyperform3.designPattern;

import java.util.HashMap;
import java.util.Map;

interface VideoServiceInterface {
	void playVideo(String userType, String videoName);
}

class RealVideoService implements VideoServiceInterface {

	@Override
	public void playVideo(String userType, String videoName) {
		System.out.println("Video Streaming for here");

	}

}

class ProxyVideoService implements VideoServiceInterface {

	private RealVideoService realVideoService;
	private Map<String, String> cachedVideos = new HashMap<>();

	public ProxyVideoService(RealVideoService realVideoService) {
		this.realVideoService = realVideoService;
	}

	@Override
	public void playVideo(String userType, String videoName) {

		if (!userType.equals("PREMIUM")) {
			System.out.println("Normal User Could not access Video");
			return;
		}

		if (cachedVideos.containsKey(videoName)) {
			System.out.println("Streaming cached video: " + videoName);
		} else {
			realVideoService.playVideo(userType, videoName);
			cachedVideos.put(videoName, videoName);
		}

	}

}

public class ProxyDesignPattern {

	public static void main(String[] args) {
		
		ProxyVideoService proxyVideoService = new ProxyVideoService(new RealVideoService());
		
		proxyVideoService.playVideo("NORMAL", "hey");
		proxyVideoService.playVideo("PREMIUM", "hey");
		proxyVideoService.playVideo("PREMIUM", "hey");
	
		
	}

}
