// Name: Zechariah Samuel Egyei | ID: 22478942 | Question: 4 (Abstraction)

import java.time.LocalDateTime;

public interface Schedulable {
    void schedule(LocalDateTime sendTime);

    LocalDateTime getScheduledTime();

    boolean isScheduled();

    void cancelSchedule();
}