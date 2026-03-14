package caio.portfolio.design_pattern.observer_example.model.interfaces;

import caio.portfolio.design_pattern.observer_example.model.record.AlertSentEvent;

public interface AlertReceiver {
	void receiveAlert(AlertSentEvent alertSentEvent);
}