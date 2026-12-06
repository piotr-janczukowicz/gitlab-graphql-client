package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectMemberRelationTest extends AbstractClosedStringEnumTest<GitLabProjectMemberRelation> {

    GitLabProjectMemberRelationTest() {
        super(
                GitLabProjectMemberRelation.class,
                GitLabProjectMemberRelation::of,
                GitLabProjectMemberRelation::value,
                "unknown-value");
    }
}
