package com.gmail.notification.service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gmail.notification.service.Entity.MailConfig;

public interface MailConfigRepository extends JpaRepository<MailConfig, Integer>
{

}
