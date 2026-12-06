package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOrganizationSortTest extends AbstractClosedStringEnumTest<GitLabOrganizationSort> {

    GitLabOrganizationSortTest() {
        super(GitLabOrganizationSort.class, GitLabOrganizationSort::of, GitLabOrganizationSort::value, "unknown-value");
    }
}
