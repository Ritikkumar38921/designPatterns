package com.act21.hyperform3.designPattern;

import java.util.ArrayList;
import java.util.List;

// how to stay updated without constantly checking.

interface Subscriber {
	void update(String msg);
}

interface Publisher {
	void addSubscriber(Subscriber subscriber);

	void removeSubscriber(Subscriber subscriber);

	void notify(String msg);
}

class EmailSubscriber implements Subscriber {

	private String name;

	public EmailSubscriber(String name) {
		this.name = name;
	}

	@Override
	public void update(String msg) {
		System.out.println("Trigger the email logic : " + msg);
	}

}

class SMSSubscriber implements Subscriber {

	private String name;

	public SMSSubscriber(String name) {
		this.name = name;
	}

	@Override
	public void update(String msg) {
		System.out.println("Trigger the SMS logic : " + msg);
	}
}

class YouTubePublisher implements Publisher {

	private List<Subscriber> subscribers = new ArrayList<>();
	private String name;
	
	public YouTubePublisher(String name) {
		this.name = name;
	}

	@Override
	public void addSubscriber(Subscriber subscriber) {
		this.subscribers.add(subscriber);
	}

	@Override
	public void removeSubscriber(Subscriber subscriber) {
		this.subscribers.remove(subscriber);
	}

	@Override
	public void notify(String msg) {
		for (Subscriber subscriber : subscribers) {
			subscriber.update(msg);
		}
	}
	
	public void uploadNewVideo(String video) {
		this.notify(video);
	}

}

public class ObserverDesignPattern {

	public static void main(String[] args) {
		
		
		Subscriber emailSubscriber = new EmailSubscriber("email");
		Subscriber sMSubscriber = new SMSSubscriber("SMS");
		
		YouTubePublisher publisher = new YouTubePublisher("youtube");
		publisher.addSubscriber(sMSubscriber);
		publisher.addSubscriber(emailSubscriber);
		
		publisher.uploadNewVideo("video-1");
		
		publisher.removeSubscriber(emailSubscriber);
		
		publisher.uploadNewVideo("video-2");
	}

}
