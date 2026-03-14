package caio.portfolio.design_pattern.observer_example.service.listener;

import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import caio.portfolio.design_pattern.observer_example.model.interfaces.AlertReceiver;
import caio.portfolio.design_pattern.observer_example.model.record.AlertSentEvent;

@Component
public class ReceptorTwo implements AlertReceiver {

	@Async
	@EventListener
	@Override
	public void receiveAlert(AlertSentEvent alertSentEvent) {
		System.out.println("'ReceptorTwo' recebeu a mensagem: '"+alertSentEvent.msg()+"'");
	}
}