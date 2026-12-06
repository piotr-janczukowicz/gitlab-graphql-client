package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabReplicationStateEnumTest extends AbstractClosedStringEnumTest<GitLabReplicationStateEnum> {

    GitLabReplicationStateEnumTest() {
        super(
                GitLabReplicationStateEnum.class,
                GitLabReplicationStateEnum::of,
                GitLabReplicationStateEnum::value,
                "unknown-value");
    }
}
