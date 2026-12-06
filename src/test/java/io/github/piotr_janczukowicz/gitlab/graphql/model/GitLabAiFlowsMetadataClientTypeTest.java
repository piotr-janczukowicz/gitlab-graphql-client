package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiFlowsMetadataClientTypeTest extends AbstractClosedStringEnumTest<GitLabAiFlowsMetadataClientType> {

    GitLabAiFlowsMetadataClientTypeTest() {
        super(
                GitLabAiFlowsMetadataClientType.class,
                GitLabAiFlowsMetadataClientType::of,
                GitLabAiFlowsMetadataClientType::value,
                "unknown-value");
    }
}
