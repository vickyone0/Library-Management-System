package library.model;

import java.util.Objects;

/**
 * Represents a library branch.
 * Supports multi-branch functionality for the library system.
 */
public class Branch {
    private String branchId;
    private String name;
    private String address;
    private String phoneNumber;
    
    public Branch(String branchId, String name, String address, String phoneNumber) {
        this.branchId = branchId;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }
    
    // Getters
    public String getBranchId() {
        return branchId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getAddress() {
        return address;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    // Setters
    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Branch branch = (Branch) o;
        return Objects.equals(branchId, branch.branchId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(branchId);
    }
    
    @Override
    public String toString() {
        return "Branch{" +
                "branchId='" + branchId + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}

