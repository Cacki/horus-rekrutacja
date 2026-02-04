package org.example.cabinet;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FileCabinet implements Cabinet {
    private List<Folder> folders;

    public Optional<Folder> findFolderByName(String name) {
        for (Folder folder : folders) {
            Optional<Folder> found = findByNameRecursive(folder, name);
            if (found.isPresent()) {
                return found;
            }
        }
        return Optional.empty();
    }

    private Optional<Folder> findByNameRecursive(Folder folder, String name) {
        if (folder.getName().equals(name)) {
            return Optional.of(folder);
        }

        if (folder instanceof MultiFolder multi) {
            for (Folder sub : multi.getFolders()) {
                Optional<Folder> found = findByNameRecursive(sub, name);
                if (found.isPresent()) {
                    return found;
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        List<Folder> result = new ArrayList<>();
        for (Folder folder : folders) {
            collectBySize(folder, size, result);
        }
        return result;
    }

    private void collectBySize(Folder folder, String size, List<Folder> result) {
        if (folder.getSize().equals(size)) {
            result.add(folder);
        }

        if (folder instanceof MultiFolder multi) {
            for (Folder sub : multi.getFolders()) {
                collectBySize(sub, size, result);
            }
        }
    }

    public int count() {
        int sum = 0;
        for (Folder folder : folders) {
            sum += countRecursive(folder);
        }
        return sum;
    }

    private int countRecursive(Folder folder) {
        int count = 1;

        if (folder instanceof MultiFolder multi) {
            for (Folder sub : multi.getFolders()) {
                count += countRecursive(sub);
            }
        }

        return count;
    }
}
