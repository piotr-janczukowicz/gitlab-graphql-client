package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabPathLockPermissionsSelector {

    boolean deletePathLock();

    boolean destroyPathLock();
}
