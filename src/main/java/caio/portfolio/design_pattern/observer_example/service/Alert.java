package caio.portfolio.design_pattern.observer_example.service;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import caio.portfolio.design_pattern.observer_example.model.interfaces.AlertSender;
import caio.portfolio.design_pattern.observer_example.model.record.AlertSentEvent;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class Alert implements AlertSender {
	
	private final ApplicationEventPublisher applicationEventPublisher;

	@Override
	public void sendAlert(String msg) {
		AlertSentEvent alertSentEvent = new AlertSentEvent(msg);
		applicationEventPublisher.publishEvent(alertSentEvent);
	}
}