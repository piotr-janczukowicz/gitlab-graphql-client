package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackageMetadataAffectedPackageSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"affectedRange\":\"x\"" + "," + "\"distroVersion\":\"x\"" + "," + "\"fixedVersions\":[\"x\"]" + ","
                    + "\"packageName\":\"x\"" + "," + "\"purlType\":\"x\"" + "," + "\"solution\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPackageMetadataAffectedPackageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.affectedRange());
        values.add(selector.distroVersion());
        values.add(selector.fixedVersions());
        values.add(selector.packageName());
        values.add(selector.purlType());
        values.add(selector.solution());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackageMetadataAffectedPackageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackageMetadataAffectedPackageSelectorImpl::new,
                GitLabPackageMetadataAffectedPackageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", List.of("x"), "x", "x", "x");
    }
}
