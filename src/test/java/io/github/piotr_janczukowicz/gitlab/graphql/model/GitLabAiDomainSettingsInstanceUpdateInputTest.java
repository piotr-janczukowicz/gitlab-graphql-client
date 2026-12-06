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
class GitLabAiDomainSettingsInstanceUpdateInputTest {

    private static GitLabAiDomainSettingsInstanceUpdateInputBuilder valid() {
        return GitLabAiDomainSettingsInstanceUpdateInputBuilder.builder(
                ModelCatalogFixtures.aiDomainSettingsInstanceUpdateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("action", valid().action(null)),
                Arguments.of("domainSettingType", valid().domainSettingType(null)),
                Arguments.of("domains", valid().domains(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAiDomainSettingsInstanceUpdateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiDomainSettingsInstanceUpdateInput input =
                GitLabAiDomainSettingsInstanceUpdateInputBuilder.builder()
                        .action(GitLabAiDomainSettingAction.ADD)
                        .domainSettingType(GitLabAiDomainSettingType.ALLOWED)
                        .domains(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("action", "ADD"), entry("domainSettingType", "ALLOWED"), entry("domains", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiDomainSettingsInstanceUpdateInput input =
                GitLabAiDomainSettingsInstanceUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .action(GitLabAiDomainSettingAction.ADD)
                        .domainSettingType(GitLabAiDomainSettingType.ALLOWED)
                        .domains(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("action", "ADD"),
                        entry("domainSettingType", "ALLOWED"),
                        entry("domains", List.of("x")));
    }
}
