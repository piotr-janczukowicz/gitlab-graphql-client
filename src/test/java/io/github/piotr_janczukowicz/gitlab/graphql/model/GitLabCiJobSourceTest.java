package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiJobSourceTest extends AbstractClosedStringEnumTest<GitLabCiJobSource> {

    GitLabCiJobSourceTest() {
        super(GitLabCiJobSource.class, GitLabCiJobSource::of, GitLabCiJobSource::value, "unknown-value");
    }
}
