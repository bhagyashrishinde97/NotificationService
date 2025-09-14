package com.example.notificationservice.model;
@Entity
@Table(name = "notification_log", indexes = {
        @Index(name = "idx_event_id", columnList = "eventId")
})
public class NotificationLog {


}
