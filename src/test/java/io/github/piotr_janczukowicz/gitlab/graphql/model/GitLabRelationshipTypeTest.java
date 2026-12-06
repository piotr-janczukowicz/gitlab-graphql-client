package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabRelationshipTypeTest extends AbstractClosedStringEnumTest<GitLabRelationshipType> {

    GitLabRelationshipTypeTest() {
        super(GitLabRelationshipType.class, GitLabRelationshipType::of, GitLabRelationshipType::value, "unknown-value");
    }
}
