package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGeoRegistrySortTest extends AbstractClosedStringEnumTest<GitLabGeoRegistrySort> {

    GitLabGeoRegistrySortTest() {
        super(GitLabGeoRegistrySort.class, GitLabGeoRegistrySort::of, GitLabGeoRegistrySort::value, "unknown-value");
    }
}
