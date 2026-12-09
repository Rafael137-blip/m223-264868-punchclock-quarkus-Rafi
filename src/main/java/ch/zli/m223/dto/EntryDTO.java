
package ch.zli.m223.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.AssertTrue;

public class EntryDTO {

    @NotNull
    private LocalDateTime checkIn;

    @NotNull
    private LocalDateTime checkOut;

    public LocalDateTime getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDateTime checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDateTime getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDateTime checkOut) {
        this.checkOut = checkOut;
    }

    @AssertTrue(message = "Check-in muss vor Check-out liegen")
    public boolean isCheckInBeforeCheckOut() {
        return checkIn == null || checkOut == null || checkIn.isBefore(checkOut);
    }
}
