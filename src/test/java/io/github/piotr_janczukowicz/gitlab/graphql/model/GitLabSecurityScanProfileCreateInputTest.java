package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabSecurityScanProfileCreateInputTest {

    private static GitLabSecurityScanProfileCreateInputBuilder valid() {
        return GitLabSecurityScanProfileCreateInputBuilder.builder(
                ModelCatalogFixtures.securityScanProfileCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("namespaceId", valid().namespaceId(null)),
                Arguments.of("scanType", valid().scanType(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("triggers", valid().triggers(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabSecurityScanProfileCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityScanProfileCreateInput input = GitLabSecurityScanProfileCreateInputBuilder.builder()
                .namespaceId("x")
                .scanType(GitLabSecurityScanProfileType.SAST)
                .name("x")
                .description("x")
                .triggers(List.of(GitLabSecurityScanProfileTriggerInputBuilder.builder()
                        .triggerType(GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("namespaceId", "x"),
                        entry("scanType", "SAST"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("triggers", List.of(Map.ofEntries(entry("triggerType", "DEFAULT_BRANCH_PIPELINE")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityScanProfileCreateInput input = GitLabSecurityScanProfileCreateInputBuilder.builder()
                .clientMutationId("x")
                .namespaceId("x")
                .scanType(GitLabSecurityScanProfileType.SAST)
                .name("x")
                .description("x")
                .triggers(List.of(GitLabSecurityScanProfileTriggerInputBuilder.builder()
                        .triggerType(GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE)
                        .build()))
                .stripDefaults(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespaceId", "x"),
                        entry("scanType", "SAST"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("triggers", List.of(Map.ofEntries(entry("triggerType", "DEFAULT_BRANCH_PIPELINE")))),
                        entry("stripDefaults", true));
    }
}
