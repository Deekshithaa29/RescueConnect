package com.rescueconnect.backend.service;

import com.rescueconnect.backend.model.Notifications;
import com.rescueconnect.backend.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    // Create a notification
    public Notifications sendNotification(Long userId, String title, String message, String type, Long referenceId) {
        Notifications notification = Notifications.builder()
                .userId(userId)
                .title(title)
                .message(message)
                .type(type)
                .referenceId(referenceId)
                .timestamp(System.currentTimeMillis())
                .seen(false)
                .build();

        return notificationRepository.save(notification);
    }

    // Get all notifications for a user
    public List<Notifications> getUserNotifications(Long userId) {
        return notificationRepository.findByUserIdOrderByTimestampDesc(userId);
    }

    // Mark notification as read
    public Notifications markAsSeen(Long id) {
        Notifications n = notificationRepository.findById(id).orElse(null);
        if (n != null) {
            n.setSeen(true);
            return notificationRepository.save(n);
        }
        return null;
    }
}
