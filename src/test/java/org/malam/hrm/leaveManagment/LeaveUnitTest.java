package org.malam.hrm.leaveManagment;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.malam.hrm.employeeManagement.models.Employee;
import org.malam.hrm.leaveManagement.models.Leave;
import org.malam.hrm.leaveManagement.models.LeaveStatus;
import org.malam.hrm.leaveManagement.models.LeaveType;
import org.malam.hrm.leaveManagement.services.InMemoryLeaveRepository;
import org.malam.hrm.leaveManagement.services.LeaveService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class LeaveUnitTest {

    private InMemoryLeaveRepository leaveRepository;
    private LeaveService leaveService;
    private Employee testEmployee;
    Leave leaveRequest;

    @BeforeEach
    public void setUp() {

        leaveRepository = new InMemoryLeaveRepository();

        leaveService = new LeaveService(leaveRepository);

        // Add a test employee to the in-memory repository
         testEmployee = new Employee(
                12345L,
                "Zeray",
                "Kalayu",
                "Mehari",
                "Mr.",
                "Jr.",
                "Zee",
                'M',
                LocalDate.of(1984, 5, 28),
                new BigDecimal("175"),
                new BigDecimal("70.5"),
                "Mebrahte",
                "Married",
                "ETH123456789",
                "KEB123456",
                "DL123456",
                LocalDate.of(2025, 1, 20),
                "PPT123456789",
                LocalDate.of(2030, 1, 1),
                new BigDecimal("10"),
                "No comments",
                "Senior Software Developer",
                new BigDecimal("75000.00"),
                LocalDate.of(2020, 1, 15),
                "Active"
        );

        // Arrange
         leaveRequest = new Leave(1L,
                testEmployee,
                LeaveType.ANNUAL_LEAVE,
                LocalDate.of(2024, 11, 10),
                LocalDate.of(2024, 11, 30),
                30,
                LeaveStatus.PENDING,"");

        //leaveRepository.save(leaveRequest);
    }

    /*
    * User Story for an employee requesting leave
    * As an employee, I want to submit leave requests through the HRM system so that I can formally request time off and receive a timely response
    *
    */
    @Test
    public void testSubmitLeaveRequest() throws IllegalAccessException {
        // Arrange
        Leave leave = new Leave(2L,
                testEmployee,
                LeaveType.ANNUAL_LEAVE,
                LocalDate.of(2024, 11, 10),
                LocalDate.of(2024, 11, 30),
                30,
                LeaveStatus.PENDING,"");


        // Act
        //You can use either leave or leaveRequest
        Leave leaveRetrieved = leaveService.submitLeaveRequest(leaveRequest);
         System.out.print("LeaveDays = "+ leaveRetrieved.getLeaveDays());

        // Assert
        assertNotNull(leave);
        assertEquals(testEmployee.getEmployeeId(), leaveRetrieved.getEmployee().getEmployeeId());
        assertEquals(LeaveType.ANNUAL_LEAVE, leaveRetrieved.getLeaveType());
        assertEquals(LocalDate.of(2024, 11, 10), leaveRetrieved.getFromDate());
        assertEquals(LocalDate.of(2024, 11, 30), leaveRetrieved.getThruDate());
        assertEquals(21, leaveRetrieved.getLeaveDays()); // Assuming 6 days of leave
        assertEquals(LeaveStatus.PENDING, leaveRetrieved.getStatus()); // Initial status should be PENDING
    }


    /*
    * As an employee manager, I want to review leave requests from my team members so that I can ensure adequate coverage and manage team availability.
    *
     */

    @Test
    public void testReviewLeaveRequestAndApprove() throws IllegalAccessException {
        // Arrange
         Leave leave = leaveService.submitLeaveRequest(leaveRequest);

        // Act
        leaveService.reviewLeaveRequest(leave.getLeaveId(), true); // Reject leave

        // Assert
        Optional<Leave> reviewedLeave = leaveService.getLeave(leave.getLeaveId());
        assertEquals(LeaveStatus.APPROVED, reviewedLeave.get().getStatus());
    }

    /*
     * As an employee manager, I want to review leave requests from my team members so that I can reject based on the given information.
     *
     */

    @Test
    public void testReviewLeaveRequestAndReject() throws IllegalAccessException {
        // Arrange
        Leave leave = leaveService.submitLeaveRequest(leaveRequest);

        // Act
        leaveService.reviewLeaveRequest(leave.getLeaveId(), false); // Reject leave
        leave.setReasonOfRejection("Work Load...");

        // Assert
        Optional<Leave> reviewedLeave = leaveService.getLeave(leave.getLeaveId());
        assertEquals(LeaveStatus.REJECTED, reviewedLeave.get().getStatus());
    }

    /*
    *
    * As an HR Admin, I want to define and update leave types (e.g., vacation, sick leave, personal leave) so that employees are aware of their options when requesting time off.
     */
    @Test
    public void testReviewLeaveRequestAndApproveByHRManager() throws IllegalAccessException {
        // Arrange
        Leave leave = leaveService.submitLeaveRequest(leaveRequest);

        // Act
        leaveService.reviewLeaveRequest(leave.getLeaveId(), true); // Reject leave

        // Assert
        Optional<Leave> reviewedLeave = leaveService.getLeave(leave.getLeaveId());
        assertEquals(LeaveStatus.APPROVED, reviewedLeave.get().getStatus());
    }

}
