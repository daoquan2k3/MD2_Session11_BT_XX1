package ss11;

import java.time.LocalDate;
import java.util.Scanner;

public class ss11_xx1 {
    public static class ProjectManagement {
        static void main() {
            Scanner sc = new Scanner(System.in);
            Employee[] e = new Employee[100];
            int indexEmp = 0;
            Project[] p = new Project[100];
            int indexP = 0;
            while (true) {
                System.out.println("===================QUẢN LÝ DỰ ÁN====================");
                System.out.println("1. Quản lý nhân viên");
                System.out.println("2. Quản lý dự án");
                System.out.println("3. Thoát");
                System.out.println("====================================================");
                System.out.println("Lựa chọn của bạn: ");
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        employeeManagement(sc, e, indexEmp);
                        break;
                    case 2:
                        projectManagement(sc, p, indexP, indexEmp, e);
                        break;
                    case 3:
                        System.exit(0);
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                        break;
                }
            }
        }

        static void employeeManagement(Scanner sc, Employee[] employee, int indexEmployee) {
            while (true) {
                System.out.println("===================QUẢN LÝ NHÂN VIÊN==================");
                System.out.println("1. Thêm nhân viên");
                System.out.println("2. Hiển thị danh sách nhân viên");
                System.out.println("3. Cập nhật thông tin nhân viên");
                System.out.println("4. Xóa nhân viên");
                System.out.println("5. Tìm kiếm nhân viên theo tên");
                System.out.println("6. Sắp xếp nhân viên theo lương giảm dần");
                System.out.println("7. Thoát");
                System.out.println("=======================================================");
                System.out.println("Lựa chọn của bạn: ");
                int empChoice = Integer.parseInt(sc.nextLine());
                switch (empChoice) {
                    case 1:
                        System.out.println("Nhập số nhân viên muốn thêm: ");
                        int count = Integer.parseInt(sc.nextLine());
                        for (int i = 0; i < count; i++) {
                            employee[indexEmployee] = new Employee();
                            employee[indexEmployee].inputData(sc, employee, indexEmployee);
                            indexEmployee++;
                        }
                        break;
                    case 2:
                        for (int i = 0; i < indexEmployee; i++) {
                            employee[i].displayData();
                        }
                        break;
                    case 3:
                        System.out.println("Nhập id nhân viên cần cập nhật: ");
                        String updateID = sc.nextLine();
                        for (int i = 0; i < indexEmployee; i++) {
                            if (employee[i].getEmployeeId().equalsIgnoreCase(updateID)) {
                                employee[i].inputData(sc, employee, indexEmployee);
                            }
                        }
                        break;
                    case 4:
                        System.out.println("Nhập id nhân viên cần xóa: ");
                        String deleteId = sc.nextLine();
                        int deleteIdx = -1;
                        for (int i = 0; i < indexEmployee; i++) {
                            if (employee[i].getEmployeeId().equalsIgnoreCase(deleteId)) {
                                deleteIdx = i;
                                break;
                            }
                        }
                        if (deleteIdx != -1) {
                            for(int j = deleteIdx; j < indexEmployee - 1; j++) {
                                employee[j] = employee[j + 1];
                            }
                            employee[indexEmployee - 1] = null;
                            indexEmployee--;
                        } else {
                            System.out.println("Không tìm thấy ID nhân viên");
                        }
                        break;
                    case 5:
                        System.out.println("Nhập tên nhân viên cần tìm: ");
                        String findName = sc.nextLine();
                        for (int i = 0; i < indexEmployee; i++) {
                            if(employee[i].getEmployeeName().toLowerCase().contains(findName.toLowerCase())) {
                                employee[i].displayData();
                            }
                        }
                        break;
                    case 6:
                        System.out.println("Danh sách nhân viên sau khi sắp xếp: ");
                        for(int i = 0; i < indexEmployee - 1; i++) {
                            for(int j = i + 1; j < indexEmployee; j++) {
                                if(employee[i].getSalary() < employee[j].getSalary()) {
                                    Employee temp = employee[j];
                                    employee[j] = employee[i];
                                    employee[i] = temp;
                                }
                            }
                        }
                        break;
                    case 7:
                        return;
                }
            }
        }

        static void projectManagement(Scanner sc, Project[] project, int indexProject, int indexEmployee, Employee[] employee) {
            while (true) {
                System.out.println("===================QUẢN LÝ DỰ ÁN===================");
                System.out.println("1. Thêm dự án");
                System.out.println("2. Hiển thị danh sách dự án");
                System.out.println("3. Cập nhật thông tin dự án");
                System.out.println("4. Xóa dự án (Chỉ khi chưa có nhân viên tham gia)");
                System.out.println("5. Thêm nhân viên vào dự án");
                System.out.println("6. Tìm dự án theo tên");
                System.out.println("7. Thống kê số lượng nhân viên theo vai trò trong từng dự án");
                System.out.println("8. Tìm dự án đang chạy và gần kết thúc nhất");
                System.out.println("9. Thoát");
                System.out.println("===================================================");
                System.out.println("Lựa chọn của bạn: ");
                int prjChoice = Integer.parseInt(sc.nextLine());
                switch (prjChoice) {
                    case 1:
                        project[indexProject] = new Project();
                        project[indexProject].inputData(sc, project, indexProject, employee, indexEmployee);
                        indexProject++;
                        System.out.println("Thêm dự án thành công!");
                        break;
                    case 2:
                        for (int i = 0; i < indexProject; i++) {
                            project[i].displayData();
                        }
                        break;
                    case 3:
                        System.out.println("Nhập mã dự án muốn cập nhật: ");
                        String updateID = sc.nextLine();
                        for (int i = 0; i < indexProject; i++) {
                            if (project[i].getProjectId().equalsIgnoreCase(updateID)) {
                                project[i].inputData(sc, project, indexProject, employee, indexEmployee);
                            }
                        }
                        break;
                    case 4:
                        System.out.println("Nhập mã dự án muốn xóa: ");
                        String deleteID = sc.nextLine();
                        int deleteIndx = -1;
                        for (int i = 0; i < indexProject; i++) {
                            if (project[i].getProjectId().equalsIgnoreCase(deleteID)) {
                                if (project[i].getEmployee() == null || project[i].getEmployee().length == 0) {
                                    deleteIndx = i;
                                } else {
                                    System.err.println("Dự án đã có nhân viên, không thể xóa!");
                                }
                            }
                        }
                        if (deleteIndx != -1) {
                            for (int j = deleteIndx; j < indexProject - 1; j++) {
                                project[j] = project[j + 1];
                            }
                            project[indexProject - 1] = null;
                            indexProject--;
                            System.out.println("Xóa thành công!");
                        }
                        break;
                    case 5:
                        System.out.println("Nhập số lượng nhân viên muốn thêm: ");
                        int inputEmp = Integer.parseInt(sc.nextLine());
                        for (int i = 0; i < inputEmp; i++) {
                            project[i].setEmployee(employee);
                        }
                        break;
                    case 6:
                        System.out.println("Nhập tên dự án muốn tìm: ");
                        String updateName = sc.nextLine();
                        for (int i = 0; i < indexEmployee; i++) {
                            if(employee[i].getEmployeeName().toLowerCase().contains(updateName.toLowerCase())) {
                                employee[i].displayData();
                            }
                        }
                        break;
                    case 7:
                        System.out.println("Danh sách nhân viên theo vai trò");
                        for(int i = 0; i < indexProject; i++) {
                            if(employee[i].getRole() == Role.Dev) {
                                System.out.println("Develop");
                                employee[i].displayData();
                            } else if (employee[i].getRole() == Role.BA){
                                System.out.println("BA");
                                employee[i].displayData();
                            } else if (employee[i].getRole() == Role.PM) {
                                System.out.println("PM");
                                employee[i].displayData();
                            } else {
                                System.out.println("Tester");
                                employee[i].displayData();
                            }
                        }
                        break;
                    case 8:
                        Project targetProject = null;
                        for (int i = 0; i < indexProject; i++) {
                            if (project[i].getStatus() == Status.RUNNING) {
                                if (targetProject == null || project[i].getEndDate().isBefore(targetProject.getEndDate())) {
                                    targetProject = project[i];
                                }
                            }
                        }
                        if (targetProject != null) {
                            System.out.println("Dự án đang chạy sắp kết thúc:");
                            targetProject.displayData();
                        } else {
                            System.out.println("Không có dự án nào đang chạy.");
                        }
                        break;
                    case 9:
                        return;
                }
            }
        }
    }

    public enum Role {
        Dev,
        Tester,
        PM,
        BA
    }

    public static class Employee {
        private String employeeId;
        private String employeeName;
        private Role role;
        private double salary;

        public Employee() {
        }

        public Employee(String employeeId, String employeeName, Role role, double salary) {
            this.employeeId = employeeId;
            this.employeeName = employeeName;
            this.role = role;
            this.salary = salary;
        }

        public String getEmployeeId() {
            return employeeId;
        }

        public void setEmployeeId(String employeeId) {
            this.employeeId = employeeId;
        }

        public String getEmployeeName() {
            return employeeName;
        }

        public void setEmployeeName(String employeeName) {
            this.employeeName = employeeName;
        }

        public Role getRole() {
            return role;
        }

        public void setRole(Role role) {
            this.role = role;
        }

        public double getSalary() {
            return salary;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }

        void inputData(Scanner sc, Employee[] arrEmp, int index) {
            this.employeeId = inputEmpId(sc, arrEmp, index);
            this.employeeName = inputEmpName(sc);
            this.role = inputRole(sc);
            this.salary = inputSalary(sc);
        }

        void displayData() {
            System.out.printf("ID: %-6s | Tên: %-31s | Vai trò: %-8s | Lương: %-15.2f", employeeId, employeeName, role, salary);
        }

        String inputEmpId(Scanner sc, Employee[] arrEmp, int index) {
            while (true) {
                System.out.println("Nhập mã nhân viên(bắt đầu bằng ký tự E và có 5 ký tự, ví dụ: E0001): ");
                String employeeId = sc.nextLine();
                if (employeeId.matches("^[E].{4}$")) {
                    boolean isExist = false;
                    for (int i = 0; i < index; i++) {
                        if (arrEmp[i].getEmployeeId().equalsIgnoreCase(employeeId)) {
                            isExist = true;
                            break;
                        }
                    }
                    if (!isExist) {
                        return employeeId;
                    } else {
                        System.err.println("Mã không đúng định dạng, vui lòng nhập lại!");
                    }
                }
            }
        }

        String inputEmpName(Scanner sc) {
            while (true) {
                System.out.println("Nhập tên nhân viên(tối thiểu từ 6-30 ký tự): ");
                String employeeName = sc.nextLine();
                if (employeeName.length() < 6 || employeeName.length() > 30) {
                    System.err.println("Vượt quá giới hạn, vui lòng nhập lại!");
                } else {
                    return employeeName;
                }
            }
        }

        Role inputRole(Scanner sc) {
            Role[] roles = Role.values();
            while (true) {
                System.out.println("Chọn vai trò của nv (0.Dev, 1.Tester, 2.PM, 3.BA): ");
                try {
                    int choice = Integer.parseInt(sc.nextLine());
                    return roles[choice];
                } catch (Exception e) {
                    System.err.println("Vui lòng chọn số từ 0 đến " + (roles.length - 1));
                }
            }
        }

        double inputSalary(Scanner sc) {
            while (true) {
                System.out.println("Nhập lương của nhân viên: ");
                try {
                    double s = Double.parseDouble(sc.nextLine());
                    if (s >= 0) return s;
                    else System.err.println("Lương không được âm!");
                } catch (NumberFormatException e) {
                    System.err.println("Vui lòng nhập số thực hợp lệ cho lương!");
                }
            }
        }
    }

    public enum Status {
        PLANNING,
        RUNNING,
        FINISHED
    }

    public static class Project {
        private String projectId;
        private String projectName;
        private LocalDate startDate;
        private LocalDate endDate;
        Employee[] employee;
        Status status;

        public Project() {
        }

        public Project(String projectId, String projectName, LocalDate startDate, LocalDate endDate, Employee[] employee, Status status) {
            this.projectId = projectId;
            this.projectName = projectName;
            this.startDate = startDate;
            this.endDate = endDate;
            this.employee = employee;
            this.status = status;
        }

        public String getProjectId() {
            return projectId;
        }

        public void setProjectId(String projectId) {
            this.projectId = projectId;
        }

        public String getProjectName() {
            return projectName;
        }

        public void setProjectName(String projectName) {
            this.projectName = projectName;
        }

        public LocalDate getStartDate() {
            return startDate;
        }

        public void setStartDate(LocalDate startDate) {
            this.startDate = startDate;
        }

        public LocalDate getEndDate() {
            return endDate;
        }

        public void setEndDate(LocalDate endDate) {
            this.endDate = endDate;
        }

        public Employee[] getEmployee() {
            return employee;
        }

        public void setEmployee(Employee[] employee) {
            this.employee = employee;
        }

        public Status getStatus() {
            return status;
        }

        public void setStatus(Status status) {
            this.status = status;
        }

        void inputData(Scanner sc, Project[] arrProject, int index, Employee[] arrEmp, int empIndex) {
            this.projectId = inputProjectId(sc, arrProject, index);
            this.projectName = inputProjectName(sc, arrProject, index);
            this.startDate = inputStartDate(sc);
            this.endDate = inputEndDate(sc, startDate);
            this.employee = inputEmployee(sc, arrEmp, empIndex);
            this.status = inputStatus(sc);
        }

        void displayData() {
            System.out.println("--------------------------------------------------");
            System.out.println("THÔNG TIN DỰ ÁN");
            System.out.printf("Mã dự án   : %s\n", this.projectId);
            System.out.printf("Tên dự án  : %s\n", this.projectName);
            System.out.printf("Ngày bắt đầu: %s\n", this.startDate);
            System.out.printf("Ngày kết thúc: %s\n", this.endDate);
            System.out.printf("Trạng thái : %s\n", this.status);

            System.out.println("Danh sách nhân viên tham gia:");
            if (this.employee == null || this.employee.length == 0) {
                System.out.println("   (Chưa có nhân viên nào)");
            } else {
                // Tiêu đề bảng nhân viên
                System.out.printf("   %-10s | %-20s | %-10s | %-10s\n", "ID", "Tên nhân viên", "Vai trò", "Lương");
                System.out.println("   ------------------------------------------------------------");
                for (Employee emp : this.employee) {
                    if (emp != null) {
                        System.out.printf("   %-10s | %-20s | %-10s | %-10.2f\n",
                                emp.getEmployeeId(),
                                emp.getEmployeeName(),
                                emp.getRole(),
                                emp.getSalary());
                    }
                }
            }
            System.out.println("--------------------------------------------------");
        }

        String inputProjectId(Scanner sc, Project[] arrProject, int index) {
            while (true) {
                System.out.println("Nhập mã dự án(Bắt đầu bằng chữ P, có 5 ký tự): ");
                String projectId = sc.nextLine();
                if (projectId.matches("^[P].{4}$")) {
                    boolean isExist = false;
                    for (int i = 0; i < index; i++) {
                        if (arrProject[i].getProjectId().equalsIgnoreCase(projectId)) {
                            isExist = true;
                            break;
                        }
                    }
                    if (!isExist) {
                        return projectId;
                    } else {
                        System.err.println("Mã không hợp lệ, vui lòng nhập lai!");
                    }
                }
            }
        }

        String inputProjectName(Scanner sc, Project[] arrProject, int index) {
            while (true) {
                System.out.println("Nhập tên dự án(10-50 ký tự): ");
                String projectName = sc.nextLine();
                if (projectName.length() >= 10 && projectName.length() <= 50) {
                    boolean isExist = false;
                    for (int i = 0; i < index; i++) {
                        if (arrProject[i].getProjectName().equalsIgnoreCase(projectName)) {
                            isExist = true;
                            break;
                        }
                    }
                    if (!isExist) {
                        return projectName;
                    } else {
                        System.err.println("Tên đã tồn tại");
                    }
                } else {
                    System.err.println("Độ dài không hợp lệ, vui lòng nhập lại");
                }
            }
        }

        LocalDate inputStartDate(Scanner sc) {
            while (true) {
                try {
                    System.out.println("Nhập ngày bắt đầu(yyyy-mm-dd): ");
                    return LocalDate.parse(sc.nextLine());
                } catch (Exception e) {
                    System.out.println("Định dạng không hợp lệ, vui lòng nhập lại!");
                }
            }
        }

        LocalDate inputEndDate(Scanner sc, LocalDate startDateValue) {
            while (true) {
                try {
                    System.out.println("Nhập ngày kết thúc (yyyy-mm-dd): ");
                    LocalDate endDate = LocalDate.parse(sc.nextLine());
                    if (startDateValue == null || endDate.isAfter(startDateValue)) {
                        return endDate;
                    } else {
                        System.err.println("Ngày kết thúc phải sau ngày bắt đầu (" + startDateValue + ")!");
                    }
                } catch (Exception e) {
                    System.err.println("Định dạng ngày không hợp lệ!");
                }
            }
        }

        Employee[] inputEmployee(Scanner sc, Employee[] arrEmp, int empIndex) {
            if (empIndex == 0) {
                System.err.println("Không có nhân viên trong hệ thống!");
                return new Employee[0];
            }
            System.out.println("Nhập số lượng nhân viên tham gia dự án: ");
            int count = Integer.parseInt(sc.nextLine());
            Employee[] projectEmps = new Employee[count];
            for (int i = 0; i < count; i++) {
                while (true) {
                    System.out.println("Danh sách nhân viên hiện có!");
                    for (int j = 0; j < empIndex; j++) {
                        System.out.printf("%d. ID: %s | Tên: %s\n", j, arrEmp[j].getEmployeeId(), arrEmp[j].getEmployeeName());
                    }
                    System.out.println("Chọn nhân viên thứ " + (i + 1) + " (nhập số thứ tự): ");
                    int choice = Integer.parseInt(sc.nextLine());

                    if (choice >= 0 && choice < empIndex) {
                        projectEmps[i] = arrEmp[choice];
                        break;
                    } else {
                        System.err.println("Lựa chọn không hợp lệ!");
                    }
                }
            }
            return projectEmps;
        }

        Status inputStatus(Scanner sc) {
            Status[] statuses = Status.values();
            while (true) {
                System.out.println("Chọn trạng thái: 0.PLANNING, 1.RUNNING, 2.FINISHED");
                try {
                    int choice = Integer.parseInt(sc.nextLine());
                    return statuses[choice];
                } catch (Exception e) {
                    System.err.println("Vui lòng chọn từ 0 đến " + (statuses.length - 1));
                }
            }
        }
    }
}
