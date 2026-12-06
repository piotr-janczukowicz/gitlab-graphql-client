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
class GitLabAiDomainSettingsNamespaceUpdateInputTest {

    private static GitLabAiDomainSettingsNamespaceUpdateInputBuilder valid() {
        return GitLabAiDomainSettingsNamespaceUpdateInputBuilder.builder(
                ModelCatalogFixtures.aiDomainSettingsNamespaceUpdateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("action", valid().action(null)),
                Arguments.of("domainSettingType", valid().domainSettingType(null)),
                Arguments.of("domains", valid().domains(null)),
                Arguments.of("namespaceId", valid().namespaceId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAiDomainSettingsNamespaceUpdateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiDomainSettingsNamespaceUpdateInput input =
                GitLabAiDomainSettingsNamespaceUpdateInputBuilder.builder()
                        .action(GitLabAiDomainSettingAction.ADD)
                        .domainSettingType(GitLabAiDomainSettingType.ALLOWED)
                        .domains(List.of("x"))
                        .namespaceId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("action", "ADD"),
                        entry("domainSettingType", "ALLOWED"),
                        entry("domains", List.of("x")),
                        entry("namespaceId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiDomainSettingsNamespaceUpdateInput input =
                GitLabAiDomainSettingsNamespaceUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .action(GitLabAiDomainSettingAction.ADD)
                        .domainSettingType(GitLabAiDomainSettingType.ALLOWED)
                        .domains(List.of("x"))
                        .namespaceId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("action", "ADD"),
                        entry("domainSettingType", "ALLOWED"),
                        entry("domains", List.of("x")),
                        entry("namespaceId", "x"));
    }
}
