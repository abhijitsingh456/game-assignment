package com.zapak.games.entity;

import com.zapak.games.enums.Platform;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class DeviceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "device_id")
    private Long deviceId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(name = "unique_device_id")
    private String uniqueDeviceId;

    @Enumerated(EnumType.STRING)
    @Column(name = "platform")
    private Platform platform;

}
