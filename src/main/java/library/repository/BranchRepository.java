package library.repository;

import library.model.Branch;
import java.util.*;

/**
 * Repository for managing library branches.
 */
public class BranchRepository {
    private final Map<String, Branch> branches; // Branch ID -> Branch
    
    public BranchRepository() {
        this.branches = new HashMap<>();
    }
    
    public void addBranch(Branch branch) {
        branches.put(branch.getBranchId(), branch);
    }
    
    public void removeBranch(String branchId) {
        branches.remove(branchId);
    }
    
    public Branch getBranchById(String branchId) {
        return branches.get(branchId);
    }
    
    public List<Branch> getAllBranches() {
        return new ArrayList<>(branches.values());
    }
    
    public boolean branchExists(String branchId) {
        return branches.containsKey(branchId);
    }
    
    public void updateBranch(Branch branch) {
        if (branches.containsKey(branch.getBranchId())) {
            branches.put(branch.getBranchId(), branch);
        }
    }
}

