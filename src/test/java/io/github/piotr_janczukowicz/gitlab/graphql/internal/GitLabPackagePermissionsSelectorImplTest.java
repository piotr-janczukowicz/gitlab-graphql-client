package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackagePermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"destroyPackage\":true" + "}";

    private static List<Object> readWithArguments(final GitLabPackagePermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.destroyPackage());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackagePermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackagePermissionsSelectorImpl::new,
                GitLabPackagePermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
