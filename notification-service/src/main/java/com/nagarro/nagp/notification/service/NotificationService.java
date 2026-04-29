package com.nagarro.nagp.notification.service;

import com.nagarro.nagp.notification.dto.NotificationDTO;

/**
 * @author laxmanthagan
 *
 */
public interface NotificationService {
	void sendEmail(NotificationDTO notificationDTO);
}
