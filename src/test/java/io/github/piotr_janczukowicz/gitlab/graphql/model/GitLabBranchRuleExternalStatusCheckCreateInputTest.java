package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabBranchRuleExternalStatusCheckCreateInputTest {

    private static GitLabBranchRuleExternalStatusCheckCreateInputBuilder valid() {
        return GitLabBranchRuleExternalStatusCheckCreateInputBuilder.builder(
                ModelCatalogFixtures.branchRuleExternalStatusCheckCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("branchRuleId", valid().branchRuleId(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("externalUrl", valid().externalUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabBranchRuleExternalStatusCheckCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenSharedSecretIsACredential() {
        final GitLabBranchRuleExternalStatusCheckCreateInput value =
                GitLabBranchRuleExternalStatusCheckCreateInputBuilder.builder(
                                ModelCatalogFixtures.branchRuleExternalStatusCheckCreateInput())
                        .sharedSecret("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("sharedSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.sharedSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBranchRuleExternalStatusCheckCreateInput input =
                GitLabBranchRuleExternalStatusCheckCreateInputBuilder.builder()
                        .branchRuleId("x")
                        .name("x")
                        .externalUrl("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("branchRuleId", "x"), entry("name", "x"), entry("externalUrl", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBranchRuleExternalStatusCheckCreateInput input =
                GitLabBranchRuleExternalStatusCheckCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .branchRuleId("x")
                        .name("x")
                        .externalUrl("x")
                        .sharedSecret("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("branchRuleId", "x"),
                        entry("name", "x"),
                        entry("externalUrl", "x"),
                        entry("sharedSecret", "x"));
    }
}
