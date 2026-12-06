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
class GitLabCustomFieldCreateInputTest {

    private static GitLabCustomFieldCreateInputBuilder valid() {
        return GitLabCustomFieldCreateInputBuilder.builder(ModelCatalogFixtures.customFieldCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("groupPath", valid().groupPath(null)),
                Arguments.of("fieldType", valid().fieldType(null)),
                Arguments.of("name", valid().name(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCustomFieldCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCustomFieldCreateInput input = GitLabCustomFieldCreateInputBuilder.builder()
                .groupPath("x")
                .fieldType(GitLabCustomFieldType.SINGLE_SELECT)
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("groupPath", "x"), entry("fieldType", "SINGLE_SELECT"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCustomFieldCreateInput input = GitLabCustomFieldCreateInputBuilder.builder()
                .clientMutationId("x")
                .groupPath("x")
                .fieldType(GitLabCustomFieldType.SINGLE_SELECT)
                .name("x")
                .selectOptions(List.of(GitLabCustomFieldSelectOptionInputBuilder.builder()
                        .value("x")
                        .build()))
                .workItemTypeIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupPath", "x"),
                        entry("fieldType", "SINGLE_SELECT"),
                        entry("name", "x"),
                        entry("selectOptions", List.of(Map.ofEntries(entry("value", "x")))),
                        entry("workItemTypeIds", List.of("x")));
    }
}
