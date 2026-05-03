package com.campus.ems.repository;

import com.campus.ems.model.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}

@Repository
interface EventRepository extends JpaRepository<Event, Long> {
    Page<Event> findByStatus(Event.Status status, Pageable pageable);
    Page<Event> findByStatusAndCategory(Event.Status status, Event.Category category, Pageable pageable);
    @Query("SELECT e FROM Event e WHERE e.status = 'PUBLISHED' AND (LOWER(e.title) LIKE LOWER(CONCAT('%', :q, '%')) OR LOWER(e.description) LIKE LOWER(CONCAT('%', :q, '%')))")
    Page<Event> searchPublished(@Param("q") String query, Pageable pageable);
    List<Event> findByOrganizerIdOrderByCreatedAtDesc(Long organizerId);
    @Query("SELECT COUNT(e) FROM Event e WHERE e.status = 'PUBLISHED'")
    long countPublished();
    @Query("SELECT COUNT(e) FROM Event e WHERE e.status = 'COMPLETED'")
    long countCompleted();
}

@Repository
interface VenueRepository extends JpaRepository<Venue, Long> {
    List<Venue> findByIsAvailableTrue();
}

@Repository
interface EventRegistrationRepository extends JpaRepository<EventRegistration, Long> {
    Optional<EventRegistration> findByEventIdAndUserId(Long eventId, Long userId);
    List<EventRegistration> findByUserId(Long userId);
    List<EventRegistration> findByEventId(Long eventId);
    boolean existsByEventIdAndUserId(Long eventId, Long userId);
    long countByEventId(Long eventId);
    @Query("SELECT COUNT(r) FROM EventRegistration r WHERE r.registrationStatus = 'CONFIRMED'")
    long countTotalRegistrations();
}

@Repository
interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
    List<Announcement> findByTargetRoleInOrderByIsPinnedDescCreatedAtDesc(List<Announcement.TargetRole> roles);
}

@Repository
interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByEventId(Long eventId);
    Optional<Feedback> findByEventIdAndUserId(Long eventId, Long userId);
    @Query("SELECT AVG(f.rating) FROM Feedback f WHERE f.event.id = :eventId")
    Double avgRatingByEvent(@Param("eventId") Long eventId);
}

@Repository
interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserIdOrderByCreatedAtDesc(Long userId);
    long countByUserIdAndIsReadFalse(Long userId);
    void deleteByUserId(Long userId);
}
