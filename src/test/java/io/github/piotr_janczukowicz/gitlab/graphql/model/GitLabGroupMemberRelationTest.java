package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupMemberRelationTest extends AbstractClosedStringEnumTest<GitLabGroupMemberRelation> {

    GitLabGroupMemberRelationTest() {
        super(
                GitLabGroupMemberRelation.class,
                GitLabGroupMemberRelation::of,
                GitLabGroupMemberRelation::value,
                "unknown-value");
    }
}
