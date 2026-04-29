package com.nagarro.nagp.notification.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.nagarro.nagp.notification.dto.NotificationDTO;
import com.nagarro.nagp.notification.service.NotificationService;

/**
 * @author laxmanthagan
 *
 */
@Service
public class NotificationServiceImpl implements NotificationService {

	private static final Logger log = LoggerFactory.getLogger(NotificationServiceImpl.class);

	@Override
	public void sendEmail(NotificationDTO notificationDTO) {
		log.info("<<<============="+notificationDTO.getNotificationType() + "::Email Send Successfully ===========>>>");
	}

}
