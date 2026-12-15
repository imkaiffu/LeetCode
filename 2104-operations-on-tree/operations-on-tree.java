class LockingTree {

    private int[] parent;
    private int[] lockedBy;
    private List<List<Integer>> children;

    public LockingTree(int[] parent) {
        int n = parent.length;
        this.parent = parent;
        this.lockedBy = new int[n];
        this.children = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            children.get(parent[i]).add(i);
        }
    }

    public boolean lock(int num, int user) {
        if (lockedBy[num] != 0) {
            return false;
        }
        lockedBy[num] = user;
        return true;
    }

    public boolean unlock(int num, int user) {
        if (lockedBy[num] != user) {
            return false;
        }
        lockedBy[num] = 0;
        return true;
    }

    public boolean upgrade(int num, int user) {
        if (lockedBy[num] != 0) {
            return false;
        }

        int curr = parent[num];
        while (curr != -1) {
            if (lockedBy[curr] != 0) {
                return false;
            }
            curr = parent[curr];
        }

        if (!hasLockedDescendant(num)) {
            return false;
        }

        unlockDescendants(num);
        lockedBy[num] = user;
        return true;
    }

    private boolean hasLockedDescendant(int node) {
        for (int child : children.get(node)) {
            if (lockedBy[child] != 0 || hasLockedDescendant(child)) {
                return true;
            }
        }
        return false;
    }

    private void unlockDescendants(int node) {
        for (int child : children.get(node)) {
            lockedBy[child] = 0;
            unlockDescendants(child);
        }
    }
}

/**
 * Your LockingTree object will be instantiated and called as such:
 * LockingTree obj = new LockingTree(parent);
 * boolean param_1 = obj.lock(num,user);
 * boolean param_2 = obj.unlock(num,user);
 * boolean param_3 = obj.upgrade(num,user);
 */