package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMlModelsOrderByTest extends AbstractClosedStringEnumTest<GitLabMlModelsOrderBy> {

    GitLabMlModelsOrderByTest() {
        super(GitLabMlModelsOrderBy.class, GitLabMlModelsOrderBy::of, GitLabMlModelsOrderBy::value, "unknown-value");
    }
}
