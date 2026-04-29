package com.nagarro.nagp.notification.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nagarro.nagp.notification.dto.NotificationDTO;
import com.nagarro.nagp.notification.service.NotificationService;

/**
 * @author laxmanthagan
 *
 */
@RestController
@RequestMapping("notification")
public class NotificationController {
	
	@Autowired
	private NotificationService notificationService;

	@PostMapping("/sendEmail")
	void sendEmail(@RequestBody NotificationDTO notificationDTO) {
		notificationService.sendEmail(notificationDTO);
	}
}
