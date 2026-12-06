package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMemberSortTest extends AbstractClosedStringEnumTest<GitLabMemberSort> {

    GitLabMemberSortTest() {
        super(GitLabMemberSort.class, GitLabMemberSort::of, GitLabMemberSort::value, "unknown-value");
    }
}
