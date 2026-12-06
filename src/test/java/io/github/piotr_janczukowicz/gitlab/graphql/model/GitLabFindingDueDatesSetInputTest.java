package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabFindingDueDatesSetInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFindingUuidIsNull() {
        final GitLabFindingDueDatesSetInputBuilder builder = GitLabFindingDueDatesSetInputBuilder.builder(
                        ModelCatalogFixtures.findingDueDatesSetInput())
                .findingUuid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("findingUuid");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabFindingDueDatesSetInput input =
                GitLabFindingDueDatesSetInputBuilder.builder().findingUuid("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("findingUuid", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabFindingDueDatesSetInput input = GitLabFindingDueDatesSetInputBuilder.builder()
                .findingUuid("x")
                .dueDate(OptionalNull.of(LocalDate.of(2024, 5, 1)))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("findingUuid", "x"), entry("dueDate", "2024-05-01"));
    }

    @Test
    void toVariable_shouldSendNull_whenDueDateIsExplicitlyNull() {
        final GitLabFindingDueDatesSetInput input = GitLabFindingDueDatesSetInputBuilder.builder()
                .findingUuid("x")
                .dueDate(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("dueDate", null);
    }
}
