package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiFlowTriggerKindTest extends AbstractClosedStringEnumTest<GitLabAiFlowTriggerKind> {

    GitLabAiFlowTriggerKindTest() {
        super(
                GitLabAiFlowTriggerKind.class,
                GitLabAiFlowTriggerKind::of,
                GitLabAiFlowTriggerKind::value,
                "unknown-value");
    }
}
