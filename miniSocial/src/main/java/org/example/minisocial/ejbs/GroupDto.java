package org.example.minisocial.ejbs;

import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.util.Objects;
import java.util.Set;

/**
 * DTO for {@link Group}
 */
public class GroupDto implements Serializable {
    private final Long id;
    @NotNull
    private final String name;
    private final Set<String> adminNames;
    private final Set<String> memberNames;
    private final Boolean isOpen;

    public GroupDto(Long id, String name, Set<String> adminNames, Set<String> memberNames, Boolean isOpen) {
        this.id = id;
        this.name = name;
        this.adminNames = adminNames;
        this.memberNames = memberNames;
        this.isOpen = isOpen;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Set<String> getAdminNames() {
        return adminNames;
    }

    public Set<String> getMemberNames() {
        return memberNames;
    }

    public Boolean getIsOpen() {
        return isOpen;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GroupDto entity = (GroupDto) o;
        return Objects.equals(this.id, entity.id) &&
                Objects.equals(this.name, entity.name) &&
                Objects.equals(this.adminNames, entity.adminNames) &&
                Objects.equals(this.memberNames, entity.memberNames) &&
                Objects.equals(this.isOpen, entity.isOpen);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, adminNames, memberNames, isOpen);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "id = " + id + ", " +
                "name = " + name + ", " +
                "adminNames = " + adminNames + ", " +
                "memberNames = " + memberNames + ", " +
                "isOpen = " + isOpen + ")";
    }
}